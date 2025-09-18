def call(){
 sh ''' 
     echo "Building the application"
     mvn clean install -DskipTests 
        
   '''
}
